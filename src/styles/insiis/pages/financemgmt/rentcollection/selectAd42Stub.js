//ODA Generated JavaScript Stub for RentCollectionVS.java.selectAd42
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectAd42Stub.js"></script>
function selectAd42(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/rentcollection/SelectAd42Action.do?method=selectAd42',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

