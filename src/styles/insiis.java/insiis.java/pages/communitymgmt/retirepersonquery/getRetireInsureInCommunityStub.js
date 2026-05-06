//ODA Generated JavaScript Stub for RetirePersonQueryVS.java.getRetireInsureInCommunity
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRetireInsureInCommunityStub.js"></script>
function getRetireInsureInCommunity(eaz076,aac031,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/retirepersonquery/GetRetireInsureInCommunityAction.do?method=getRetireInsureInCommunity',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

