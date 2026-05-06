//ODA Generated JavaScript Stub for BenefitBatchAdjustVS.java.searchPersonInfoDepend
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchPersonInfoDependStub.js"></script>
function searchPersonInfoDepend(aaz001,eae003,aaa036,eac049,aae144,aae019s,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.aaa036 = aaa036;
  ODA_TRANSMIT_OBJECT.eac049 = eac049;
  ODA_TRANSMIT_OBJECT.aae144 = aae144;
  ODA_TRANSMIT_OBJECT.aae019s = aae019s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitbatchadjust/SearchPersonInfoDependAction.do?method=searchPersonInfoDepend',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

