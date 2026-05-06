//ODA Generated JavaScript Stub for AllocateMonthlyDrgsVS.java.savePlan
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="savePlanStub.js"></script>
function savePlan(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allocatemonthlydrgs/SavePlanAction.do?method=savePlan',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

