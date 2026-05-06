//ODA Generated JavaScript Stub for MedicalQueryVS.java.getRescueObject
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRescueObjectStub.js"></script>
function getRescueObject(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalquery/GetRescueObjectAction.do?method=getRescueObject',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

