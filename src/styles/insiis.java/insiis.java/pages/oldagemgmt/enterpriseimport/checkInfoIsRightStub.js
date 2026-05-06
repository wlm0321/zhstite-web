//ODA Generated JavaScript Stub for EnterpriseImportVS.java.checkInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInfoIsRightStub.js"></script>
function checkInfoIsRight(info,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterpriseimport/CheckInfoIsRightAction.do?method=checkInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

