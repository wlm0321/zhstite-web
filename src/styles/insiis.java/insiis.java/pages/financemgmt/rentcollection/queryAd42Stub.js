//ODA Generated JavaScript Stub for RentCollectionVS.java.queryAd42
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryAd42Stub.js"></script>
function queryAd42(eac064,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac064 = eac064;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/rentcollection/QueryAd42Action.do?method=queryAd42',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

