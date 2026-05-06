//ODA Generated JavaScript Stub for LowMarginalHouseholdsVS.java.getACN2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getACN2Stub.js"></script>
function getACN2(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/lowmarginalhouseholds/GetACN2Action.do?method=getACN2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

