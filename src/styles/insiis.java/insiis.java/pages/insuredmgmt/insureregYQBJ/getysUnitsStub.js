//ODA Generated JavaScript Stub for UmemploymentInsureVS.java.getysUnits
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getysUnitsStub.js"></script>
function getysUnits(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetysUnitsAction.do?method=getysUnits',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

