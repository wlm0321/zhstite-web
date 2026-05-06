//ODA Generated JavaScript Stub for PersonconinfoVS.java.getEac101zj
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEac101zjStub.js"></script>
function getEac101zj(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetEac101zjAction.do?method=getEac101zj',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

