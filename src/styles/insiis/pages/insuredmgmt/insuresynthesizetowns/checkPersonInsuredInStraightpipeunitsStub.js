//ODA Generated JavaScript Stub for InsuresynthesizeTownsVS.java.checkPersonInsuredInStraightpipeunits
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonInsuredInStraightpipeunitsStub.js"></script>
function checkPersonInsuredInStraightpipeunits(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/CheckPersonInsuredInStraightpipeunitsAction.do?method=checkPersonInsuredInStraightpipeunits',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

