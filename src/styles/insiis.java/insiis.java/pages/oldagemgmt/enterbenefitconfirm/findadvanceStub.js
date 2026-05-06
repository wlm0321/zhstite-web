//ODA Generated JavaScript Stub for EnterbenefitConfirmVS.java.findadvance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findadvanceStub.js"></script>
function findadvance(date,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.date = date;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitconfirm/FindadvanceAction.do?method=findadvance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

