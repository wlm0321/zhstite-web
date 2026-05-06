//ODA Generated JavaScript Stub for InjuryRegAlterVS.java.checkInjuryDate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInjuryDateStub.js"></script>
function checkInjuryDate(aac001,aaz001,alc020,alc020y,alc020m,alc020s,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  ODA_TRANSMIT_OBJECT.alc020y = alc020y;
  ODA_TRANSMIT_OBJECT.alc020m = alc020m;
  ODA_TRANSMIT_OBJECT.alc020s = alc020s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/injuryregalter/CheckInjuryDateAction.do?method=checkInjuryDate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

