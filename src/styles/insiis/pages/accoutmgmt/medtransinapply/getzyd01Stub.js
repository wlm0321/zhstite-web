//ODA Generated JavaScript Stub for MedTransinApplyVS.java.getzyd01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getzyd01Stub.js"></script>
function getzyd01(aaz308,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/medtransinapply/Getzyd01Action.do?method=getzyd01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

