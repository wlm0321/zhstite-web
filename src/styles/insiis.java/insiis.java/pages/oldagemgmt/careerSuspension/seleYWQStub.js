//ODA Generated JavaScript Stub for CareerSuspensionVS.java.seleYWQ
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleYWQStub.js"></script>
function seleYWQ(date,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.date = date;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/careerSuspension/SeleYWQAction.do?method=seleYWQ',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

