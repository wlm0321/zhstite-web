//ODA Generated JavaScript Stub for SocietyInsureQueryVS.java.getSocietyInsureInCommunity
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSocietyInsureInCommunityStub.js"></script>
function getSocietyInsureInCommunity(eaz076,aac031,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz076 = eaz076;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/societyinsurequery/GetSocietyInsureInCommunityAction.do?method=getSocietyInsureInCommunity',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

