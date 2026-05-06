//ODA Generated JavaScript Stub for LowMarginalHouseholdsVS.java.judgeLowMarginalHouseholds
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="judgeLowMarginalHouseholdsStub.js"></script>
function judgeLowMarginalHouseholds(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/lowmarginalhouseholds/JudgeLowMarginalHouseholdsAction.do?method=judgeLowMarginalHouseholds',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

