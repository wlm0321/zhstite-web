//ODA Generated JavaScript Stub for MedSubMaintainVS.java.medSubQuery1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="medSubQuery1Stub.js"></script>
function medSubQuery1(msmqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.msmqDTO = msmqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medsubmaintain/MedSubQuery1Action.do?method=medSubQuery1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

