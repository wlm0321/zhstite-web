//ODA Generated JavaScript Stub for PersonconinfoVS.java.getAae005zj
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAae005zjStub.js"></script>
function getAae005zj(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetAae005zjAction.do?method=getAae005zj',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

