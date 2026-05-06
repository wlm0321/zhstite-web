//ODA Generated JavaScript Stub for MzInstituPayMentVS.java.monthsendfinanace2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="monthsendfinanace2Stub.js"></script>
function monthsendfinanace2(begin,end,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begin = begin;
  ODA_TRANSMIT_OBJECT.end = end;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/MzInstitupayment/Monthsendfinanace2Action.do?method=monthsendfinanace2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

