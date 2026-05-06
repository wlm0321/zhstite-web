//ODA Generated JavaScript Stub for MedSubMaintainVS.java.medSubQuery3
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="medSubQuery3Stub.js"></script>
function medSubQuery3(msmqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.msmqDTO = msmqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medsubmaintain/MedSubQuery3Action.do?method=medSubQuery3',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

