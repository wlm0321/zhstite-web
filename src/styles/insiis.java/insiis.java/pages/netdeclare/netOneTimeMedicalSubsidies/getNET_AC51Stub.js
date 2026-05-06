//ODA Generated JavaScript Stub for NetOneTimeMedicalSubsidiesVS.java.getNET_AC51
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNET_AC51Stub.js"></script>
function getNET_AC51(begindate,enddate,aae135,eac001,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.begindate = begindate;
  ODA_TRANSMIT_OBJECT.enddate = enddate;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netOneTimeMedicalSubsidies/GetNET_AC51Action.do?method=getNET_AC51',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

