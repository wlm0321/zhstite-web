//ODA Generated JavaScript Stub for CollectionParaMaintainVS.java.getCollectionPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectionParaStub.js"></script>
function getCollectionPara(aae140,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/collectionparamaintain/GetCollectionParaAction.do?method=getCollectionPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

