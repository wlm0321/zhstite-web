//ODA Generated JavaScript Stub for MzInstituPayMentVS.java.monthsendfinanace
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="monthsendfinanaceStub.js"></script>
function monthsendfinanace(begin,end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/MzInstitupayment/MonthsendfinanaceAction.do?method=monthsendfinanace',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

