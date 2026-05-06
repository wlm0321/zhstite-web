//ODA Generated JavaScript Stub for BenefitverifilyVS.java.count1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="count1Stub.js"></script>
function count1(grid1Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid1Data = grid1Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitverifily/Count1Action.do?method=count1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

