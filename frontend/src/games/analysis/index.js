import React from "react";
import { Table } from "reactstrap";
import tokenService from "../../services/token.service";
import useFetchData from "../../util/useFetchData";

export default function GameAnalysis({ gameId }) {
  const analysis = useFetchData(
    `/api/v1/games/${gameId}/analysis`,
    tokenService.getLocalAccessToken()
  );

  return (
    <div>
      <h1>Game analysis - {analysis.event}</h1>
      {analysis.commentaries?.length > 0 && (
        <Table>
          <thead>
            <tr>
              <th>Date</th>
              <th>Title</th>
              <th>Comment</th>
            </tr>
          </thead>
          <tbody>
            {analysis.commentaries.map((commentary, index) => (
              <tr key={index}>
                <td>{commentary.createdAt}</td>
                <td>{commentary.title}</td>
                <td>{commentary.text}</td>
              </tr>
            ))}
          </tbody>
        </Table>
      )}
      {analysis.evaluations?.length > 0 && (
        <Table>
          <thead>
            <tr>
              <th>Move</th>
              <th>Depth</th>
              <th>Mate</th>
            </tr>
          </thead>
          <tbody>
            {analysis.evaluations.map((evaluation, index) => (
              <tr key={index}>
                <td>{evaluation.move}</td>
                <td>{evaluation.depth}</td>
                <td>{evaluation.mateIn}</td>
              </tr>
            ))}
          </tbody>
        </Table>
      )}
    </div>
  );
}
