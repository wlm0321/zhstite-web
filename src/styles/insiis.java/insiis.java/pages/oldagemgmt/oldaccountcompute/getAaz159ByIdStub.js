//ODA Generated JavaScript Stub for OldAccountComVS.java.getAaz159ById
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz159ByIdStub.js"></script>
function getAaz159ById(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/oldaccountcompute/GetAaz159ByIdAction.do?method=getAaz159ById',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

