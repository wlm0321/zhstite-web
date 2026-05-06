//ODA Generated JavaScript Stub for UnemploymentQueryVS.java.getUnemploymentInfoInCommunity
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnemploymentInfoInCommunityStub.js"></script>
function getUnemploymentInfoInCommunity(eaz076,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/unemploymentquery/GetUnemploymentInfoInCommunityAction.do?method=getUnemploymentInfoInCommunity',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

