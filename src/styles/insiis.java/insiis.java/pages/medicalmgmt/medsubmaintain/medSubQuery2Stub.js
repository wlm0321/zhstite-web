//ODA Generated JavaScript Stub for MedSubMaintainVS.java.medSubQuery2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="medSubQuery2Stub.js"></script>
function medSubQuery2(msmqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.msmqDTO = msmqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medsubmaintain/MedSubQuery2Action.do?method=medSubQuery2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

