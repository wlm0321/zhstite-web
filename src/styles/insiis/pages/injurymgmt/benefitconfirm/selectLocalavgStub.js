//ODA Generated JavaScript Stub for BenefitConfirmVS.java.selectLocalavg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectLocalavgStub.js"></script>
function selectLocalavg(ala040,alc040,alc020,ala041,alc034,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ala040 = ala040;
  ODA_TRANSMIT_OBJECT.alc040 = alc040;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  ODA_TRANSMIT_OBJECT.ala041 = ala041;
  ODA_TRANSMIT_OBJECT.alc034 = alc034;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/SelectLocalavgAction.do?method=selectLocalavg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

