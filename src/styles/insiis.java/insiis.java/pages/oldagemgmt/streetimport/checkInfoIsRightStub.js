//ODA Generated JavaScript Stub for StreetImportVS.java.checkInfoIsRight
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInfoIsRightStub.js"></script>
function checkInfoIsRight(info,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.info = info;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/streetimport/CheckInfoIsRightAction.do?method=checkInfoIsRight',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

