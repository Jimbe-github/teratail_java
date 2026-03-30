package teratail_java.q_g4nz72eje6qq0x;
//package issues;

import java.util.*;

import javax.swing.text.Position;
/*
public class Portfolio{
    private Map<Issue, Position> portfolio = new HashMap<>();

    public Map<Issue, Position> getPortfolio(){
        return this.portfolio;
    }

    public void addPosition(Position p){
        Position samePosition = findPosition(p.getIssue());
        Map<Issue, Position> portfolio = this.getPortfolio();
        if(samePosition == null){
            portfolio.put(p.getIssue(), p);
        }else{
            double sum = samePosition.getAmount() + p.getAmount();
            Position newPosition = new Position();
            newPosition.setIssue(samePosition.getIssue());
            newPosition.setAmount(sum);
            portfolio.put(p.getIssue(), newPosition);
        }
    }

    public Position findPosition(Issue issue){
        Map<Issue, Position> portfolio = this.getPortfolio();
        boolean exist = portfolio.containsKey(issue);
        if(exist){
            return portfolio.get(issue);
        }else{
            return null;
        }
    }

    public Set<Position> getPositions(IssueType issueType){
        Set<Position> setPosition = new HashSet<>();
        Map<Issue, Position> portfolio = this.getPortfolio();
        for(IssueType portfolioIssueType : portfolio.values().issue.getIssue()){
            if(issueType = portfolioIssueType){
                setPosition.add(portfolioIssueType);
            }
        }
        return setPosition;
    }
}
*/