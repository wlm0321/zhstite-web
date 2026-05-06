//ODA Generated JavaScript Stub for BenefitConfirmVS.java.calSoldier
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calSoldierStub.js"></script>
function calSoldier(aac001,aaz159,aaz159s,aic162,aae201,aac022,eae007,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.aaz159s = aaz159s;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  ODA_TRANSMIT_OBJECT.aae201 = aae201;
  ODA_TRANSMIT_OBJECT.aac022 = aac022;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/newbenefitconfirm/CalSoldierAction.do?method=calSoldier',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

