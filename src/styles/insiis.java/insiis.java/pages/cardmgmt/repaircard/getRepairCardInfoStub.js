//ODA Generated JavaScript Stub for RepairCardVS.java.getRepairCardInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRepairCardInfoStub.js"></script>
function getRepairCardInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/repaircard/GetRepairCardInfoAction.do?method=getRepairCardInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

