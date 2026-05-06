//ODA Generated JavaScript Stub for DBTKOldBenfitconfirmVS.java.calSoldier
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calSoldierStub.js"></script>
function calSoldier(aac001,eae007,aac022,aic162t,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.aac022 = aac022;
  ODA_TRANSMIT_OBJECT.aic162t = aic162t;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/dbtkoldbenfitconfirm/CalSoldierAction.do?method=calSoldier',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

