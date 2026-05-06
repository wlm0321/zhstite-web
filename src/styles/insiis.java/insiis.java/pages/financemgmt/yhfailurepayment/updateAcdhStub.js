//ODA Generated JavaScript Stub for YhfailurePaymentVS.java.updateAcdh
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateAcdhStub.js"></script>
function updateAcdh(ead001,aae008,aae009,aae010,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  ODA_TRANSMIT_OBJECT.aae008 = aae008;
  ODA_TRANSMIT_OBJECT.aae009 = aae009;
  ODA_TRANSMIT_OBJECT.aae010 = aae010;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/yhfailurepayment/UpdateAcdhAction.do?method=updateAcdh',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

