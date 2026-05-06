//ODA Generated JavaScript Stub for RankAlterVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,eae007,elc001,ala040,alc060,alc020,biaoji,biaoji2,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.elc001 = elc001;
  ODA_TRANSMIT_OBJECT.ala040 = ala040;
  ODA_TRANSMIT_OBJECT.alc060 = alc060;
  ODA_TRANSMIT_OBJECT.alc020 = alc020;
  ODA_TRANSMIT_OBJECT.biaoji = biaoji;
  ODA_TRANSMIT_OBJECT.biaoji2 = biaoji2;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/rankalter/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

