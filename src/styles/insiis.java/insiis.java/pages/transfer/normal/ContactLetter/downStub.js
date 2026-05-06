//ODA Generated JavaScript Stub for ContactletterDownVS.java.down
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downStub.js"></script>
function down(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/contactletter/DownAction.do?method=down',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

