//ODA Generated JavaScript Stub for ContactletterDownVS.java.selectIC89
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectIC89Stub.js"></script>
function selectIC89(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/contactletter/SelectIC89Action.do?method=selectIC89',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

