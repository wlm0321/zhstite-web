//ODA Generated JavaScript Stub for BenefitverifilyVS.java.BenfitverifyQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="BenfitverifyQueryStub.js"></script>
function BenfitverifyQuery(bfDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.bfDTO = bfDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitverifily/BenfitverifyQueryAction.do?method=BenfitverifyQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

