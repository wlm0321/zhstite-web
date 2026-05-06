//ODA Generated JavaScript Stub for HuiTuiVS.java.huituijf
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="huituijfStub.js"></script>
function huituijf(opseno,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.opseno = opseno;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/YGZWpublic/huitui/HuituijfAction.do?method=huituijf',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

