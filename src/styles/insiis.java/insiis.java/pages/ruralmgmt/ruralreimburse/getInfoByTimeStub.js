//ODA Generated JavaScript Stub for ReiExpVS.java.getInfoByTime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoByTimeStub.js"></script>
function getInfoByTime(eiDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eiDTO = eiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetInfoByTimeAction.do?method=getInfoByTime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

