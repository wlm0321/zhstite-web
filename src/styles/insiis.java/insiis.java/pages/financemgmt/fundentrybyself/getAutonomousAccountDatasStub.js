//ODA Generated JavaScript Stub for FundEntryBySelfVS.java.getAutonomousAccountDatas
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAutonomousAccountDatasStub.js"></script>
function getAutonomousAccountDatas(aaz001,aac001,aae140,aae002,ead136,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.ead136 = ead136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/fundentrybyself/GetAutonomousAccountDatasAction.do?method=getAutonomousAccountDatas',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

