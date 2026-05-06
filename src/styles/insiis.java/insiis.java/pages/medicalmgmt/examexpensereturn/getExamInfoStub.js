//ODA Generated JavaScript Stub for ExamExpenseReturnVS.java.getExamInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getExamInfoStub.js"></script>
function getExamInfo(merDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.merDTO = merDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/examexpensereturn/GetExamInfoAction.do?method=getExamInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

