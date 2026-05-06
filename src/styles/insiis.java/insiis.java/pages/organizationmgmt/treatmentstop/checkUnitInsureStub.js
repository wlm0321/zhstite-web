//ODA Generated JavaScript Stub for TreatmentstopVS.java.checkUnitInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUnitInsureStub.js"></script>
function checkUnitInsure(ab01Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab01Data = ab01Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/treatmentstop/CheckUnitInsureAction.do?method=checkUnitInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

