//ODA Generated JavaScript Stub for MedTransinApplyVS.java.getzyd12
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getzyd12Stub.js"></script>
function getzyd12(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medtransinapply/Getzyd12Action.do?method=getzyd12',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

