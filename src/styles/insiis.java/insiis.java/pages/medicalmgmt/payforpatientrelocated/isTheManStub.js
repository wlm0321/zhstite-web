//ODA Generated JavaScript Stub for PayForPatientRelocatedVS.java.isTheMan
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isTheManStub.js"></script>
function isTheMan(pfesdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforpatientrelocated/IsTheManAction.do?method=isTheMan',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

