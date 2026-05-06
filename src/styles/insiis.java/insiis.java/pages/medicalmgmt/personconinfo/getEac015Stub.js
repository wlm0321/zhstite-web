//ODA Generated JavaScript Stub for PersonconinfoVS.java.getEac015
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEac015Stub.js"></script>
function getEac015(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/personconinfo/GetEac015Action.do?method=getEac015',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

