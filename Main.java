interface ResearchPaper {
    void view();
    void getAuthorName();
}

class FullResearchPaper implements ResearchPaper {
    public FullResearchPaper()
    {
    }
    @Override
    public void view(){
        System.out.println("loading the entire pdf");
    }
    @Override
    public void getAuthorName()
    {

    }
}

class ResearchPaperView implements ResearchPaper {
    FullResearchPaper fullResearchPaperInstance;
    public ResearchPaperView(){}
    @Override
    public void view(){
        if(fullResearchPaperInstance == null)
        {
            fullResearchPaperInstance = new FullResearchPaper();
        }
        fullResearchPaperInstance.view();
    }
    @Override
    public void getAuthorName(){
        
    }
}

public class Main {
    public static void main (String[] args){
        FullResearchPaper fullResearchPaper = new FullResearchPaper();
        fullResearchPaper.view();
    }
}