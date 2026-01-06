import { createRouter, createWebHistory } from 'vue-router';
import { useAuth } from '../stores/auth';
import SignIn from '../components/SignIn.vue';
import Settings from '../components/Settings.vue';
import MyDashboard from '../components/MyDashboard.vue';

// Dynamic imports for module components
import Listings from '../components/Listings.vue';
import ListingDetail from '../components/ListingDetail.vue';
import Hosts from '../components/Hosts.vue';
import HostDetail from '../components/HostDetail.vue';
import Reservations from '../components/Reservations.vue';
import ReservationDetail from '../components/ReservationDetail.vue';
import Guests from '../components/Guests.vue';
import GuestDetail from '../components/GuestDetail.vue';
import Reviews from '../components/Reviews.vue';
import ReviewDetail from '../components/ReviewDetail.vue';
import Payments from '../components/Payments.vue';
import PaymentDetail from '../components/PaymentDetail.vue';
import Amenitys from '../components/Amenitys.vue';
import AmenityDetail from '../components/AmenityDetail.vue';
import Availabilitys from '../components/Availabilitys.vue';
import AvailabilityDetail from '../components/AvailabilityDetail.vue';
import Locations from '../components/Locations.vue';
import LocationDetail from '../components/LocationDetail.vue';
import SupportTickets from '../components/SupportTickets.vue';
import SupportTicketDetail from '../components/SupportTicketDetail.vue';
import TicketResponses from '../components/TicketResponses.vue';
import TicketResponseDetail from '../components/TicketResponseDetail.vue';
import Wishlists from '../components/Wishlists.vue';
import WishlistDetail from '../components/WishlistDetail.vue';
import Inquirys from '../components/Inquirys.vue';
import InquiryDetail from '../components/InquiryDetail.vue';
import Images from '../components/Images.vue';
import ImageDetail from '../components/ImageDetail.vue';
import ListingCategorys from '../components/ListingCategorys.vue';
import ListingCategoryDetail from '../components/ListingCategoryDetail.vue';
import ListingCategoryMappings from '../components/ListingCategoryMappings.vue';
import ListingCategoryMappingDetail from '../components/ListingCategoryMappingDetail.vue';
import GuestProfiles from '../components/GuestProfiles.vue';
import GuestProfileDetail from '../components/GuestProfileDetail.vue';
import HostVerifications from '../components/HostVerifications.vue';
import HostVerificationDetail from '../components/HostVerificationDetail.vue';
import CommunityFeatures from '../components/CommunityFeatures.vue';
import CommunityFeatureDetail from '../components/CommunityFeatureDetail.vue';
import Referrals from '../components/Referrals.vue';
import ReferralDetail from '../components/ReferralDetail.vue';

const routes = [
  {
    path: '/',
    name: 'home',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: MyDashboard
  },
  
  // Dynamic module routes
  {
    path: '/listings',
    name: 'Listings',
    component: Listings
  },
  {
    path: '/listing/:id',
    name: 'ListingDetail',
    component: ListingDetail,
    props: true
  },
  {
    path: '/hosts',
    name: 'Hosts',
    component: Hosts
  },
  {
    path: '/host/:id',
    name: 'HostDetail',
    component: HostDetail,
    props: true
  },
  {
    path: '/reservations',
    name: 'Reservations',
    component: Reservations
  },
  {
    path: '/reservation/:id',
    name: 'ReservationDetail',
    component: ReservationDetail,
    props: true
  },
  {
    path: '/guests',
    name: 'Guests',
    component: Guests
  },
  {
    path: '/guest/:id',
    name: 'GuestDetail',
    component: GuestDetail,
    props: true
  },
  {
    path: '/reviews',
    name: 'Reviews',
    component: Reviews
  },
  {
    path: '/review/:id',
    name: 'ReviewDetail',
    component: ReviewDetail,
    props: true
  },
  {
    path: '/payments',
    name: 'Payments',
    component: Payments
  },
  {
    path: '/payment/:id',
    name: 'PaymentDetail',
    component: PaymentDetail,
    props: true
  },
  {
    path: '/amenitys',
    name: 'Amenitys',
    component: Amenitys
  },
  {
    path: '/amenity/:id',
    name: 'AmenityDetail',
    component: AmenityDetail,
    props: true
  },
  {
    path: '/availabilitys',
    name: 'Availabilitys',
    component: Availabilitys
  },
  {
    path: '/availability/:id',
    name: 'AvailabilityDetail',
    component: AvailabilityDetail,
    props: true
  },
  {
    path: '/locations',
    name: 'Locations',
    component: Locations
  },
  {
    path: '/location/:id',
    name: 'LocationDetail',
    component: LocationDetail,
    props: true
  },
  {
    path: '/supportTickets',
    name: 'SupportTickets',
    component: SupportTickets
  },
  {
    path: '/supportTicket/:id',
    name: 'SupportTicketDetail',
    component: SupportTicketDetail,
    props: true
  },
  {
    path: '/ticketResponses',
    name: 'TicketResponses',
    component: TicketResponses
  },
  {
    path: '/ticketResponse/:id',
    name: 'TicketResponseDetail',
    component: TicketResponseDetail,
    props: true
  },
  {
    path: '/wishlists',
    name: 'Wishlists',
    component: Wishlists
  },
  {
    path: '/wishlist/:id',
    name: 'WishlistDetail',
    component: WishlistDetail,
    props: true
  },
  {
    path: '/inquirys',
    name: 'Inquirys',
    component: Inquirys
  },
  {
    path: '/inquiry/:id',
    name: 'InquiryDetail',
    component: InquiryDetail,
    props: true
  },
  {
    path: '/images',
    name: 'Images',
    component: Images
  },
  {
    path: '/image/:id',
    name: 'ImageDetail',
    component: ImageDetail,
    props: true
  },
  {
    path: '/listingCategorys',
    name: 'ListingCategorys',
    component: ListingCategorys
  },
  {
    path: '/listingCategory/:id',
    name: 'ListingCategoryDetail',
    component: ListingCategoryDetail,
    props: true
  },
  {
    path: '/listingCategoryMappings',
    name: 'ListingCategoryMappings',
    component: ListingCategoryMappings
  },
  {
    path: '/listingCategoryMapping/:id',
    name: 'ListingCategoryMappingDetail',
    component: ListingCategoryMappingDetail,
    props: true
  },
  {
    path: '/guestProfiles',
    name: 'GuestProfiles',
    component: GuestProfiles
  },
  {
    path: '/guestProfile/:id',
    name: 'GuestProfileDetail',
    component: GuestProfileDetail,
    props: true
  },
  {
    path: '/hostVerifications',
    name: 'HostVerifications',
    component: HostVerifications
  },
  {
    path: '/hostVerification/:id',
    name: 'HostVerificationDetail',
    component: HostVerificationDetail,
    props: true
  },
  {
    path: '/communityFeatures',
    name: 'CommunityFeatures',
    component: CommunityFeatures
  },
  {
    path: '/communityFeature/:id',
    name: 'CommunityFeatureDetail',
    component: CommunityFeatureDetail,
    props: true
  },
  {
    path: '/referrals',
    name: 'Referrals',
    component: Referrals
  },
  {
    path: '/referral/:id',
    name: 'ReferralDetail',
    component: ReferralDetail,
    props: true
  },

  // Core application routes
  {
    path: '/signin',
    name: 'SignIn',
    component: SignIn
  },
//  {
//    path: '/users',
//    name: 'Users',
//    component: Users,
//    meta: { requiresAuth: true }
//  },
  {
    path: '/settings',
    name: 'Settings',
    component: Settings,
    meta: { requiresAuth: true }
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/dashboard'
  }
];

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    return savedPosition || { top: 0 };
  }
});

// Navigation guard for authentication
router.beforeEach((to, from, next) => {
  const auth = useAuth();
  
  if (to.meta.requiresAuth && !auth.isAuthenticated) {
    next({ name: 'SignIn', query: { redirect: to.fullPath } });
  } else if (to.name === 'SignIn' && auth.isAuthenticated) {
    next({ name: 'Dashboard' });
  } else {
    next();
  }
});

export default router;
