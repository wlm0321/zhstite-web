//ODA Generated JavaScript Stub for TestVS.java.quxi
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="quxiStub.js"></script>
function quxi(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/FileUpTest/QuxiAction.do?method=quxi',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

