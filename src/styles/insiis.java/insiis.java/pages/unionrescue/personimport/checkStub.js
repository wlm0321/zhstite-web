//ODA Generated JavaScript Stub for PersonImportVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(aae001,listData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.listData = listData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unionrescue/personimport/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

