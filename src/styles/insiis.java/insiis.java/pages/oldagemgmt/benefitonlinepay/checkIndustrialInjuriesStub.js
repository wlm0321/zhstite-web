//ODA Generated JavaScript Stub for BeneFitOnlinePayVS.java.checkIndustrialInjuries
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIndustrialInjuriesStub.js"></script>
function checkIndustrialInjuries(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitonlinepay/CheckIndustrialInjuriesAction.do?method=checkIndustrialInjuries',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

