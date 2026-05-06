//ODA Generated JavaScript Stub for LandtransInsureRegVS.java.getCollectionPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectionParaStub.js"></script>
function getCollectionPara(aaz289,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/landtransinsurereg/GetCollectionParaAction.do?method=getCollectionPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

