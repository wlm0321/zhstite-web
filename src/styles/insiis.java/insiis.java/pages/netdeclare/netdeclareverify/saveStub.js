//ODA Generated JavaScript Stub for NetDeclareVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(count,cae002,cae003,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.count = count;
  ODA_TRANSMIT_OBJECT.cae002 = cae002;
  ODA_TRANSMIT_OBJECT.cae003 = cae003;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

