//ODA Generated JavaScript Stub for LowMarginalHouseholdsVS.java.opinionExistsAc45
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="opinionExistsAc45Stub.js"></script>
function opinionExistsAc45(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/lowmarginalhouseholds/OpinionExistsAc45Action.do?method=opinionExistsAc45',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

