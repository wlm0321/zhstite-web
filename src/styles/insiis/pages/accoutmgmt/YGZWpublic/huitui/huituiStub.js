//ODA Generated JavaScript Stub for HuiTuiVS.java.huitui
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="huituiStub.js"></script>
function huitui(opseno,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.opseno = opseno;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/YGZWpublic/huitui/HuituiAction.do?method=huitui',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

