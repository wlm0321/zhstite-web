//ODA Generated JavaScript Stub for OldageTransOutVS.java.calculateOldAgeTransOut
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateOldAgeTransOutStub.js"></script>
function calculateOldAgeTransOut(aac001,aae140,aae030,eac071,eac165,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.eac071 = eac071;
  ODA_TRANSMIT_OBJECT.eac165 = eac165;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransout/CalculateOldAgeTransOutAction.do?method=calculateOldAgeTransOut',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

