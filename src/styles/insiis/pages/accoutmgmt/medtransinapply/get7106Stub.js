//ODA Generated JavaScript Stub for MedTransinApplyVS.java.get7106
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="get7106Stub.js"></script>
function get7106(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medtransinapply/Get7106Action.do?method=get7106',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

